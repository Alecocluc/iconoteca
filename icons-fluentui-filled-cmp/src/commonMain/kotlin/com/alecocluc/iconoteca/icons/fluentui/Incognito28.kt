package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito28: ImageVector
    get() {
        if (_Incognito28 != null) {
            return _Incognito28!!
        }
        _Incognito28 = ImageVector.Builder(
            name = "Incognito28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 14f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -5.45f, 6.25f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(2.1f)
                arcTo(5.5f, 5.5f, 0f, false, true, 20.5f, 14f)
                close()
                moveToRelative(-13f, 1.5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(17.17f, 3f)
                curveToRelative(1.43f, 0f, 2.73f, 0.8f, 3.36f, 2.08f)
                lineToRelative(2.9f, 5.83f)
                arcToRelative(17.54f, 17.54f, 0f, false, true, 2.13f, 0.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.62f, 1.36f)
                curveToRelative(-0.02f, 0f, -0.2f, -0.09f, -0.56f, -0.2f)
                curveToRelative(-0.4f, -0.13f, -1.03f, -0.31f, -1.9f, -0.5f)
                arcTo(42.21f, 42.21f, 0f, false, false, 14f, 11.5f)
                curveToRelative(-3.95f, 0f, -6.71f, 0.37f, -8.47f, 0.73f)
                arcToRelative(17.77f, 17.77f, 0f, false, false, -2.47f, 0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.62f, -1.36f)
                lineToRelative(0.2f, -0.08f)
                curveToRelative(0.1f, -0.05f, 0.28f, -0.11f, 0.5f, -0.19f)
                curveToRelative(0.35f, -0.11f, 0.83f, -0.25f, 1.44f, -0.4f)
                lineToRelative(2.89f, -5.82f)
                arcTo(3.75f, 3.75f, 0f, false, true, 10.83f, 3f)
                horizontalLineToRelative(6.34f)
                close()
            }
        }.build()
        return _Incognito28!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito28: ImageVector? = null
