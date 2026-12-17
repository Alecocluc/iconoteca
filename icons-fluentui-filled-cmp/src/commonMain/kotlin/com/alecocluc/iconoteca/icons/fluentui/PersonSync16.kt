package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSync16: ImageVector
    get() {
        if (_PersonSync16 != null) {
            return _PersonSync16!!
        }
        _PersonSync16 = ImageVector.Builder(
            name = "PersonSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.63f, 5.07f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -3.3f, 1.85f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, 3.3f, -1.85f)
                close()
                moveTo(5.6f, 8f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, 0.42f, 5.69f)
                lineToRelative(0.2f, 0.27f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                close()
                moveToRelative(0.4f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -1.72f, -0.1f)
                arcToRelative(2f, 2f, 0f, false, false, -0.66f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcTo(3f, 3f, 0f, false, true, 12f, 8.15f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcTo(3f, 3f, 0f, false, true, 9f, 12.85f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.38f, -0.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _PersonSync16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSync16: ImageVector? = null
