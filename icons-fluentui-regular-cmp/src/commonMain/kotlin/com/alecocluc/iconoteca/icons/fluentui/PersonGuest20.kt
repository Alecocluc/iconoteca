package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonGuest20: ImageVector
    get() {
        if (_PersonGuest20 != null) {
            return _PersonGuest20!!
        }
        _PersonGuest20 = ImageVector.Builder(
            name = "PersonGuest20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-5.83f, 1f)
                arcToRelative(3f, 3f, 0f, false, false, -0.17f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 9f, 17f)
                curveToRelative(0.7f, 0f, 1.38f, -0.06f, 2f, -0.18f)
                verticalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, false, 0.11f, 0.82f)
                curveToRelative(-0.67f, 0.12f, -1.38f, 0.18f, -2.11f, 0.18f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 2f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(7.17f)
                close()
                moveToRelative(3.33f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _PersonGuest20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonGuest20: ImageVector? = null
