package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardLink20: ImageVector
    get() {
        if (_ContactCardLink20 != null) {
            return _ContactCardLink20!!
        }
        _ContactCardLink20 = ImageVector.Builder(
            name = "ContactCardLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.5f)
                curveTo(2f, 4.67f, 2.67f, 4f, 3.5f, 4f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5.84f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, -1.5f, -0.34f)
                horizontalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.16f, 5f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(3f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(4f, 3.2f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.95f, -0.95f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.95f, 0.95f)
                curveToRelative(0f, 0.85f, 0.58f, 1.58f, 1.4f, 1.79f)
                lineToRelative(0.06f, 0.01f)
                curveToRelative(0.68f, 0.18f, 1.4f, 0.18f, 2.08f, 0f)
                lineToRelative(0.06f, -0.01f)
                curveToRelative(0.82f, -0.2f, 1.4f, -0.94f, 1.4f, -1.8f)
                close()
                moveTo(11.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ContactCardLink20!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardLink20: ImageVector? = null
