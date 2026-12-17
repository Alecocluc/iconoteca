package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Accessibility48: ImageVector
    get() {
        if (_Accessibility48 != null) {
            return _Accessibility48!!
        }
        _Accessibility48 = ImageVector.Builder(
            name = "Accessibility48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 14.5f)
                arcTo(5.25f, 5.25f, 0f, true, false, 24f, 4f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 0f, 10.5f)
                close()
                moveToRelative(-12.3f, -4.24f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -2.9f, 7.98f)
                lineToRelative(7.87f, 2.87f)
                curveToRelative(0.2f, 0.07f, 0.33f, 0.26f, 0.33f, 0.47f)
                verticalLineToRelative(4.44f)
                curveToRelative(0f, 0.35f, -0.07f, 0.7f, -0.2f, 1.03f)
                lineToRelative(-4.49f, 11.11f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 7.88f, 3.18f)
                lineToRelative(3.35f, -8.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0f)
                lineToRelative(3.35f, 8.27f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 7.88f, -3.18f)
                lineToRelative(-4.49f, -11.1f)
                curveToRelative(-0.13f, -0.33f, -0.2f, -0.68f, -0.2f, -1.03f)
                verticalLineToRelative(-4.45f)
                curveToRelative(0f, -0.21f, 0.14f, -0.4f, 0.33f, -0.47f)
                lineToRelative(7.87f, -2.87f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, -2.9f, -7.98f)
                lineToRelative(-3.81f, 1.38f)
                curveToRelative(-0.82f, 0.3f, -1.43f, 0.9f, -1.81f, 1.55f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, -13.35f, 0f)
                arcToRelative(3.52f, 3.52f, 0f, false, false, -1.81f, -1.55f)
                lineToRelative(-3.81f, -1.38f)
                close()
            }
        }.build()
        return _Accessibility48!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility48: ImageVector? = null
