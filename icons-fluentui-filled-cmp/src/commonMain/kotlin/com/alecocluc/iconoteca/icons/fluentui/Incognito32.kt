package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito32: ImageVector
    get() {
        if (_Incognito32 != null) {
            return _Incognito32!!
        }
        _Incognito32 = ImageVector.Builder(
            name = "Incognito32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 16f)
                arcToRelative(6f, 6f, 0f, true, true, -5.92f, 7f)
                horizontalLineToRelative(-4.16f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.16f)
                arcTo(6f, 6f, 0f, false, true, 24f, 16f)
                close()
                moveTo(8f, 18f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(20.66f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.16f, 2.79f)
                lineToRelative(2.43f, 5.9f)
                curveToRelative(0.06f, 0.14f, 0.1f, 0.28f, 0.14f, 0.42f)
                arcToRelative(41.92f, 41.92f, 0f, false, true, 1.69f, 0.38f)
                lineToRelative(0.13f, 0.03f)
                lineToRelative(0.04f, 0.01f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.1f, 0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -0.52f, 1.92f)
                lineToRelative(-0.1f, -0.03f)
                horizontalLineToRelative(-0.04f)
                lineToRelative(-0.11f, -0.03f)
                arcToRelative(24.15f, 24.15f, 0f, false, false, -1.23f, -0.29f)
                lineToRelative(-1.04f, -0.2f)
                arcToRelative(57.47f, 57.47f, 0f, false, false, -19.72f, -0.16f)
                lineToRelative(-0.92f, 0.16f)
                arcToRelative(41.7f, 41.7f, 0f, false, false, -2.27f, 0.49f)
                curveToRelative(-0.05f, 0f, -0.09f, 0.02f, -0.11f, 0.03f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(1f, 1f, 0f, false, true, -0.53f, -1.92f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.04f, -0.02f)
                lineToRelative(0.13f, -0.03f)
                arcToRelative(25.35f, 25.35f, 0f, false, true, 1.69f, -0.38f)
                curveToRelative(0.04f, -0.14f, 0.08f, -0.28f, 0.14f, -0.41f)
                lineToRelative(2.43f, -5.91f)
                lineToRelative(0.14f, -0.31f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11.34f, 3f)
                horizontalLineToRelative(9.32f)
                close()
            }
        }.build()
        return _Incognito32!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito32: ImageVector? = null
