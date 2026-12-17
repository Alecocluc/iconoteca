package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeMore32: ImageVector
    get() {
        if (_HomeMore32 != null) {
            return _HomeMore32!!
        }
        _HomeMore32 = ImageVector.Builder(
            name = "HomeMore32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.1f, 2.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.2f, 0f)
                lineToRelative(-9.75f, 8.29f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 13.54f)
                verticalLineToRelative(12.22f)
                curveTo(3f, 27.55f, 4.45f, 29f, 6.25f, 29f)
                horizontalLineToRelative(19.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.24f)
                verticalLineTo(13.54f)
                curveToRelative(0f, -0.95f, -0.42f, -1.86f, -1.15f, -2.47f)
                lineToRelative(-9.75f, -8.3f)
                close()
                moveTo(12f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(10.5f, 23f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _HomeMore32!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMore32: ImageVector? = null
