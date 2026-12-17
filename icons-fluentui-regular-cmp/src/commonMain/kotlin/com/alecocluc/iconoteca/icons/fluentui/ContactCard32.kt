package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCard32: ImageVector
    get() {
        if (_ContactCard32 != null) {
            return _ContactCard32!!
        }
        _ContactCard32 = ImageVector.Builder(
            name = "ContactCard32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-6f, 4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0f, 0f, 3.5f, -4f, 3.5f)
                reflectiveCurveToRelative(-4f, -3.5f, -4f, -3.5f)
                close()
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(7.25f)
                close()
                moveTo(5.25f, 6f)
                curveTo(4.56f, 6f, 4f, 6.56f, 4f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(7.25f)
                curveTo(28f, 6.56f, 27.44f, 6f, 26.75f, 6f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _ContactCard32!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard32: ImageVector? = null
