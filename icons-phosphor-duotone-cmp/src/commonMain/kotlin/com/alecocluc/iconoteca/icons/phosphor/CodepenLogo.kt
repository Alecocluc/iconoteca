package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CodepenLogo: ImageVector
    get() {
        if (_CodepenLogo != null) {
            return _CodepenLogo!!
        }
        _CodepenLogo = ImageVector.Builder(
            name = "CodepenLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 160f)
                lineTo(128f, 216f)
                lineTo(24f, 160f)
                lineToRelative(104f, -56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.79f, 89f)
                lineToRelative(-104f, -56f)
                arcToRelative(8f, 8f, 0f, false, false, -7.58f, 0f)
                lineToRelative(-104f, 56f)
                arcTo(8f, 8f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 4.21f, 7.05f)
                lineToRelative(104f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, 0f)
                lineToRelative(104f, -56f)
                arcTo(8f, 8f, 0f, false, false, 240f, 160f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 235.79f, 89f)
                close()
                moveTo(224f, 146.61f)
                lineTo(189.45f, 128f)
                lineTo(224f, 109.39f)
                close()
                moveToRelative(-51.43f, -27.7f)
                lineTo(136f, 99.22f)
                verticalLineTo(53.39f)
                lineTo(215.13f, 96f)
                close()
                moveToRelative(-44.57f, 24f)
                lineTo(100.3f, 128f)
                lineTo(128f, 113.09f)
                lineTo(155.7f, 128f)
                close()
                moveToRelative(-8f, -89.52f)
                verticalLineTo(99.22f)
                lineTo(83.43f, 118.91f)
                lineTo(40.87f, 96f)
                close()
                moveToRelative(-88f, 56f)
                lineTo(66.55f, 128f)
                lineTo(32f, 146.61f)
                close()
                moveToRelative(51.43f, 27.7f)
                lineTo(120f, 156.78f)
                verticalLineToRelative(45.83f)
                lineTo(40.87f, 160f)
                close()
                moveTo(136f, 202.61f)
                verticalLineTo(156.78f)
                lineToRelative(36.57f, -19.69f)
                lineTo(215.13f, 160f)
                close()
            }
        }.build()
        return _CodepenLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodepenLogo: ImageVector? = null
