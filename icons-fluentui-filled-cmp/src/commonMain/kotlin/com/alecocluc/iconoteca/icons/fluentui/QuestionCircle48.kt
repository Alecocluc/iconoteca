package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.QuestionCircle48: ImageVector
    get() {
        if (_QuestionCircle48 != null) {
            return _QuestionCircle48!!
        }
        _QuestionCircle48 = ImageVector.Builder(
            name = "QuestionCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(0.25f, 28f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(0f, -19f)
                arcTo(6.37f, 6.37f, 0f, false, false, 18f, 19.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.47f, 0.25f)
                lineToRelative(0.02f, -0.12f)
                lineToRelative(0.02f, -0.32f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 3.74f, -3.56f)
                arcTo(3.87f, 3.87f, 0f, false, true, 28f, 19.25f)
                curveToRelative(0f, 1.19f, -0.42f, 2.04f, -1.62f, 3.4f)
                lineToRelative(-0.2f, 0.23f)
                lineToRelative(-1.03f, 1.1f)
                curveToRelative(-1.64f, 1.77f, -2.32f, 2.99f, -2.31f, 4.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.44f, 0.35f)
                lineToRelative(0.03f, -0.12f)
                lineToRelative(0.02f, -0.12f)
                verticalLineToRelative(-0.13f)
                lineToRelative(0.01f, -0.16f)
                curveToRelative(0.04f, -0.8f, 0.4f, -1.49f, 1.28f, -2.5f)
                lineToRelative(0.19f, -0.22f)
                lineToRelative(1.01f, -1.08f)
                curveToRelative(1.91f, -2.06f, 2.68f, -3.41f, 2.68f, -5.53f)
                arcTo(6.36f, 6.36f, 0f, false, false, 24.25f, 13f)
                close()
            }
        }.build()
        return _QuestionCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle48: ImageVector? = null
