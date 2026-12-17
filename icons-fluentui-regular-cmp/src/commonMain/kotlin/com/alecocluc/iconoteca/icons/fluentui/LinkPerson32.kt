package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkPerson32: ImageVector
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
                moveTo(9f, 6f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                arcTo(5f, 5f, 0f, false, true, 9f, 8f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 5.64f, 11.14f)
                curveToRelative(-0.27f, -0.68f, -0.7f, -1.3f, -1.22f, -1.8f)
                arcTo(5f, 5f, 0f, false, false, 23f, 8f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -1.99f)
                horizontalLineToRelative(4f)
                close()
                moveTo(8.5f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(19f, 6f)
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
