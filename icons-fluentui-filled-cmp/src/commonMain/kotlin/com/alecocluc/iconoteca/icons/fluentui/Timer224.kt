package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Timer224: ImageVector
    get() {
        if (_Timer224 != null) {
            return _Timer224!!
        }
        _Timer224 = ImageVector.Builder(
            name = "Timer224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.4f, 12.16f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -5.4f, 9.3f)
                verticalLineToRelative(-0.21f)
                curveToRelative(0f, -1.31f, 0.6f, -2.48f, 1.53f, -3.26f)
                arcTo(1.75f, 1.75f, 0f, false, true, 15f, 16.25f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 5.4f, -4.1f)
                close()
                moveToRelative(-9.14f, -3.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.48f, 0f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(8.65f)
                close()
                moveToRelative(8f, -3.47f)
                lineToRelative(-0.09f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.9f, 1.2f)
                lineToRelative(1.15f, 1f)
                lineToRelative(0.08f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, -1.2f)
                lineToRelative(-1.15f, -1f)
                close()
                moveTo(15f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveTo(19.25f, 13f)
                arcTo(3.25f, 3.25f, 0f, false, false, 16f, 16.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcTo(1.75f, 1.75f, 0f, true, true, 19.25f, 18f)
                arcTo(3.25f, 3.25f, 0f, false, false, 16f, 21.25f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
            }
        }.build()
        return _Timer224!!
    }

@Suppress("ObjectPropertyName")
private var _Timer224: ImageVector? = null
