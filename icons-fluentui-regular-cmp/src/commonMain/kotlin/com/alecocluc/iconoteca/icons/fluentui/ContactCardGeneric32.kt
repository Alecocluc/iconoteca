package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardGeneric32: ImageVector
    get() {
        if (_ContactCardGeneric32 != null) {
            return _ContactCardGeneric32!!
        }
        _ContactCardGeneric32 = ImageVector.Builder(
            name = "ContactCardGeneric32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.92f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, true, 30f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.67f)
                close()
                moveTo(5.25f, 6f)
                curveTo(4.56f, 6f, 4f, 6.56f, 4f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.65f, -0.5f, -1.18f, -1.12f, -1.24f)
                lineTo(26.75f, 6f)
                horizontalLineTo(5.25f)
                close()
                moveTo(11f, 11f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(14f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _ContactCardGeneric32!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardGeneric32: ImageVector? = null
