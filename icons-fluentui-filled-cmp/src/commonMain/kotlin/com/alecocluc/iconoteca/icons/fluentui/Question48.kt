package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Question48: ImageVector
    get() {
        if (_Question48 != null) {
            return _Question48!!
        }
        _Question48 = ImageVector.Builder(
            name = "Question48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 5f)
                curveToRelative(-5.55f, 0f, -10f, 4.51f, -10f, 10.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                arcTo(7.06f, 7.06f, 0f, false, true, 24f, 8f)
                curveToRelative(3.83f, 0f, 7f, 3.11f, 7f, 7.25f)
                curveToRelative(0f, 1.84f, -0.45f, 2.85f, -1.02f, 3.6f)
                curveToRelative(-0.48f, 0.63f, -1.03f, 1.09f, -1.73f, 1.68f)
                lineToRelative(-1f, 0.85f)
                arcToRelative(12.25f, 12.25f, 0f, false, false, -3.3f, 4.37f)
                curveToRelative(-0.9f, 2.04f, -1.45f, 4.73f, -1.45f, 8.5f)
                verticalLineToRelative(0.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -3.48f, 0.51f, -5.73f, 1.2f, -7.28f)
                arcToRelative(9.27f, 9.27f, 0f, false, true, 2.54f, -3.35f)
                curveToRelative(0.22f, -0.18f, 0.46f, -0.38f, 0.7f, -0.6f)
                curveToRelative(0.8f, -0.66f, 1.73f, -1.43f, 2.43f, -2.35f)
                curveToRelative(1.01f, -1.33f, 1.63f, -3f, 1.63f, -5.42f)
                curveTo(34f, 9.51f, 29.55f, 5f, 24f, 5f)
                close()
                moveToRelative(0f, 37f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
            }
        }.build()
        return _Question48!!
    }

@Suppress("ObjectPropertyName")
private var _Question48: ImageVector? = null
