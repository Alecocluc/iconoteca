package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkPerson32: ImageVector
    get() {
        if (_LinkPerson32 != null) {
            return _LinkPerson32!!
        }
        _LinkPerson32 = ImageVector.Builder(
            name = "LinkPerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 6f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 0f, 14.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 0f, -9.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(13.5f, 0f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 5.97f, 11.36f)
                arcToRelative(5.01f, 5.01f, 0f, false, false, -1.6f, -2.26f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, -4.37f, -6.6f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(0.45f, 8.06f)
                curveToRelative(-0.49f, 0.08f, -0.95f, 0.23f, -1.38f, 0.44f)
                horizontalLineTo(9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.95f, 2.06f)
                close()
                moveTo(27.5f, 19f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(2.5f, 7.44f)
                curveToRelative(0f, 2.02f, -1.71f, 4.06f, -6f, 4.06f)
                reflectiveCurveToRelative(-6f, -2.03f, -6f, -4.06f)
                arcTo(2.43f, 2.43f, 0f, false, true, 20.42f, 24f)
                horizontalLineToRelative(7.16f)
                curveToRelative(1.34f, 0f, 2.42f, 1.1f, 2.42f, 2.44f)
                close()
            }
        }.build()
        return _LinkPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _LinkPerson32: ImageVector? = null
