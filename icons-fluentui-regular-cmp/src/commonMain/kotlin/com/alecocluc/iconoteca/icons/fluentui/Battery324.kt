package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Battery324: ImageVector
    get() {
        if (_Battery324 != null) {
            return _Battery324!!
        }
        _Battery324 = ImageVector.Builder(
            name = "Battery324",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineTo(15f)
                curveToRelative(0f, 0.78f, 0.6f, 1.42f, 1.36f, 1.5f)
                horizontalLineTo(17f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineTo(17f)
                close()
                moveTo(6.02f, 9f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(9f)
                horizontalLineTo(6.02f)
                close()
            }
        }.build()
        return _Battery324!!
    }

@Suppress("ObjectPropertyName")
private var _Battery324: ImageVector? = null
