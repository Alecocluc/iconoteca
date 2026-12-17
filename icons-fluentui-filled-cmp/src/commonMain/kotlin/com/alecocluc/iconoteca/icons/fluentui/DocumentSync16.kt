package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSync16: ImageVector
    get() {
        if (_DocumentSync16 != null) {
            return _DocumentSync16!!
        }
        _DocumentSync16 = ImageVector.Builder(
            name = "DocumentSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.66f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 5.2f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(10f, 1.25f)
                close()
                moveTo(5.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveTo(7f, 8f)
                verticalLineToRelative(0.15f)
                arcToRelative(3f, 3f, 0f, false, false, -3.62f, 0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                arcTo(2f, 2f, 0f, false, true, 6.48f, 9f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(-1.55f, 5.25f)
                arcToRelative(3f, 3f, 0f, false, false, 2.17f, -0.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.39f, 0.33f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.15f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, 1.45f, 0.4f)
                close()
            }
        }.build()
        return _DocumentSync16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSync16: ImageVector? = null
