package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSubtract16: ImageVector
    get() {
        if (_PersonSubtract16 != null) {
            return _PersonSubtract16!!
        }
        _PersonSubtract16 = ImageVector.Builder(
            name = "PersonSubtract16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.63f, 5.07f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.3f, 1.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.3f, -1.85f)
                close()
                moveTo(5.6f, 8f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.62f, 5.96f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                close()
                moveToRelative(4.9f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-2.12f, -5f)
                horizontalLineToRelative(4.24f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(8.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _PersonSubtract16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSubtract16: ImageVector? = null
