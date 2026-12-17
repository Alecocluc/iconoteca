package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkAdd20: ImageVector
    get() {
        if (_LinkAdd20 != null) {
            return _LinkAdd20!!
        }
        _LinkAdd20 = ImageVector.Builder(
            name = "LinkAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 4f)
                horizontalLineTo(5.78f)
                arcTo(4f, 4f, 0f, false, false, 6f, 12f)
                horizontalLineToRelative(2.09f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 11f)
                horizontalLineTo(5.8f)
                arcTo(3f, 3f, 0f, false, true, 6f, 5f)
                horizontalLineToRelative(2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.41f, -0.5f)
                close()
                moveTo(18f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-2.09f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12f, 5f)
                horizontalLineToRelative(2.2f)
                arcToRelative(3f, 3f, 0f, false, true, 2.44f, 4.43f)
                curveToRelative(0.3f, 0.13f, 0.6f, 0.29f, 0.88f, 0.47f)
                curveToRelative(0.3f, -0.56f, 0.48f, -1.21f, 0.48f, -1.9f)
                close()
                moveToRelative(-4f, -0.5f)
                horizontalLineTo(5.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(8.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                close()
                moveToRelative(5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _LinkAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkAdd20: ImageVector? = null
