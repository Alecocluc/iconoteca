package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CodepenLogo: ImageVector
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
                moveTo(234f, 92.55f)
                reflectiveCurveToRelative(-0.05f, 0f, -0.09f, -0.07f)
                lineToRelative(-104f, -56f)
                arcToRelative(4f, 4f, 0f, false, false, -3.8f, 0f)
                lineToRelative(-104f, 56f)
                lineToRelative(-0.11f, 0.08f)
                arcTo(4f, 4f, 0f, false, false, 20f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 3.45f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, 0.09f, 0.07f)
                lineToRelative(104f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, 3.8f, 0f)
                lineToRelative(104f, -56f)
                arcToRelative(0.27f, 0.27f, 0f, false, false, 0.08f, -0.07f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, -3.45f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 234f, 92.55f)
                close()
                moveToRelative(-6f, 60.75f)
                lineTo(181f, 128f)
                lineToRelative(47f, -25.3f)
                close()
                moveToRelative(-55.43f, -29.84f)
                lineTo(132f, 101.61f)
                verticalLineTo(46.7f)
                lineTo(223.56f, 96f)
                close()
                moveToRelative(-44.57f, 24f)
                lineTo(91.87f, 128f)
                lineTo(128f, 108.54f)
                lineTo(164.13f, 128f)
                close()
                moveTo(124f, 46.7f)
                verticalLineToRelative(54.91f)
                lineTo(83.43f, 123.46f)
                lineTo(32.44f, 96f)
                close()
                moveToRelative(-96f, 56f)
                lineTo(75f, 128f)
                lineTo(28f, 153.3f)
                close()
                moveToRelative(55.43f, 29.84f)
                lineTo(124f, 154.39f)
                verticalLineTo(209.3f)
                lineTo(32.44f, 160f)
                close()
                moveTo(132f, 209.3f)
                verticalLineTo(154.39f)
                lineToRelative(40.57f, -21.85f)
                lineToRelative(51f, 27.46f)
                close()
            }
        }.build()
        return _CodepenLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodepenLogo: ImageVector? = null
