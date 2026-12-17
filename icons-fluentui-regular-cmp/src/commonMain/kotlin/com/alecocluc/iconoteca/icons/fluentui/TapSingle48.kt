package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TapSingle48: ImageVector
    get() {
        if (_TapSingle48 != null) {
            return _TapSingle48!!
        }
        _TapSingle48 = ImageVector.Builder(
            name = "TapSingle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 7.5f)
                arcTo(9f, 9f, 0f, false, false, 17f, 22.73f)
                verticalLineToRelative(0.42f)
                curveToRelative(-1f, -0.24f, -2f, -0.26f, -2.95f, -0.1f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, 20.13f, -2.28f)
                lineToRelative(-0.3f, -0.06f)
                lineToRelative(-2.19f, -0.47f)
                arcTo(9f, 9f, 0f, false, false, 23.5f, 7.5f)
                close()
                moveToRelative(-2f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.59f, 0.41f, 1.1f, 0.99f, 1.22f)
                lineToRelative(6.44f, 1.39f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.45f, 4.03f)
                lineToRelative(-2.3f, 8.35f)
                curveToRelative(-0.18f, 0.69f, -0.77f, 1.2f, -1.48f, 1.27f)
                lineToRelative(-6.24f, 0.74f)
                curveToRelative(-0.05f, 0f, -0.12f, 0f, -0.21f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.27f, -0.3f)
                curveToRelative(-1.43f, -3.08f, -5.1f, -6.42f, -12.29f, -9.73f)
                arcToRelative(2.84f, 2.84f, 0f, false, true, 3.68f, -1.77f)
                lineToRelative(3.55f, 1.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.68f, -1.17f)
                verticalLineTo(16.5f)
                close()
                moveToRelative(2f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(9.47f)
                lineToRelative(-1.87f, -0.69f)
                arcToRelative(5.34f, 5.34f, 0f, false, false, -7.1f, 4.13f)
                curveToRelative(-0.15f, 0.88f, 0.32f, 1.73f, 1.11f, 2.08f)
                curveToRelative(7.3f, 3.29f, 10.4f, 6.38f, 11.48f, 8.7f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, 3.03f, 1.79f)
                lineToRelative(6.24f, -0.73f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.6f, -3.1f)
                lineToRelative(2.3f, -8.34f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -4.33f, -7.15f)
                lineTo(28f, 21.5f)
                verticalLineTo(16.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                close()
            }
        }.build()
        return _TapSingle48!!
    }

@Suppress("ObjectPropertyName")
private var _TapSingle48: ImageVector? = null
