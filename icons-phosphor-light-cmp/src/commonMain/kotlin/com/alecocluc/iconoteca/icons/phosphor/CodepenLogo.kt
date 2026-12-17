package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CodepenLogo: ImageVector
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
                moveTo(234.85f, 90.72f)
                horizontalLineToRelative(0f)
                lineToRelative(-104f, -56f)
                arcToRelative(6f, 6f, 0f, false, false, -5.68f, 0f)
                lineToRelative(-104f, 56f)
                horizontalLineToRelative(0f)
                arcTo(6f, 6f, 0f, false, false, 18f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 3.15f, 5.28f)
                horizontalLineToRelative(0f)
                lineToRelative(104f, 56f)
                arcToRelative(6f, 6f, 0f, false, false, 5.68f, 0f)
                lineToRelative(104f, -56f)
                horizontalLineToRelative(0f)
                arcTo(6f, 6f, 0f, false, false, 238f, 160f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 234.85f, 90.72f)
                close()
                moveTo(226f, 150f)
                lineTo(185.23f, 128f)
                lineToRelative(40.77f, -22f)
                close()
                moveToRelative(-53.43f, -28.77f)
                lineTo(134f, 100.42f)
                verticalLineTo(50f)
                lineToRelative(85.34f, 46f)
                close()
                moveToRelative(-44.57f, 24f)
                lineTo(96.08f, 128f)
                lineTo(128f, 110.81f)
                lineTo(159.92f, 128f)
                close()
                moveTo(122f, 50f)
                verticalLineToRelative(50.38f)
                lineTo(83.43f, 121.18f)
                lineTo(36.66f, 96f)
                close()
                moveToRelative(-92f, 56f)
                lineToRelative(40.77f, 22f)
                lineTo(30f, 150f)
                close()
                moveToRelative(53.43f, 28.76f)
                lineTo(122f, 155.58f)
                verticalLineTo(206f)
                lineTo(36.66f, 160f)
                close()
                moveTo(134f, 206f)
                verticalLineTo(155.58f)
                lineToRelative(38.57f, -20.77f)
                lineTo(219.34f, 160f)
                close()
            }
        }.build()
        return _CodepenLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodepenLogo: ImageVector? = null
