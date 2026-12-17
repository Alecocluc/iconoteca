package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CodepenLogo: ImageVector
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
            ) {
                moveTo(237.68f, 85.43f)
                lineToRelative(-104f, -56f)
                arcToRelative(12f, 12f, 0f, false, false, -11.38f, 0f)
                lineToRelative(-104f, 56f)
                arcTo(12f, 12f, 0f, false, false, 12f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 6.32f, 10.57f)
                lineToRelative(104f, 56f)
                arcToRelative(12f, 12f, 0f, false, false, 11.38f, 0f)
                lineToRelative(104f, -56f)
                arcTo(12f, 12f, 0f, false, false, 244f, 160f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 237.68f, 85.43f)
                close()
                moveTo(220f, 139.91f)
                lineTo(197.88f, 128f)
                lineTo(220f, 116.09f)
                close()
                moveToRelative(-47.43f, -25.54f)
                lineTo(140f, 96.83f)
                verticalLineTo(60.09f)
                lineTo(206.69f, 96f)
                close()
                moveToRelative(-44.57f, 24f)
                lineTo(108.74f, 128f)
                lineTo(128f, 117.63f)
                lineTo(147.26f, 128f)
                close()
                moveTo(116f, 60.09f)
                verticalLineTo(96.83f)
                lineTo(83.43f, 114.37f)
                lineTo(49.31f, 96f)
                close()
                moveToRelative(-80f, 56f)
                lineTo(58.12f, 128f)
                lineTo(36f, 139.91f)
                close()
                moveToRelative(47.43f, 25.54f)
                lineTo(116f, 159.17f)
                verticalLineToRelative(36.74f)
                lineTo(49.31f, 160f)
                close()
                moveTo(140f, 195.91f)
                verticalLineTo(159.17f)
                lineToRelative(32.57f, -17.54f)
                lineTo(206.69f, 160f)
                close()
            }
        }.build()
        return _CodepenLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodepenLogo: ImageVector? = null
