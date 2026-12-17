package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkPerson48: ImageVector
    get() {
        if (_LinkPerson48 != null) {
            return _LinkPerson48!!
        }
        _LinkPerson48 = ImageVector.Builder(
            name = "LinkPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineToRelative(-5.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0.13f, 2.5f)
                horizontalLineToRelative(5.99f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 5.92f, 11.77f)
                arcToRelative(7f, 7f, 0f, false, true, 1.4f, 2.28f)
                arcTo(9.96f, 9.96f, 0f, false, false, 44f, 20f)
                close()
                moveToRelative(-23f, -8.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-6.03f)
                arcTo(10f, 10f, 0f, false, false, 14f, 30f)
                horizontalLineToRelative(5.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.13f, -2.5f)
                horizontalLineToRelative(-5.99f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0.24f, -15f)
                horizontalLineToRelative(5.88f)
                curveToRelative(0.63f, -0.07f, 1.12f, -0.6f, 1.12f, -1.25f)
                close()
                moveToRelative(14f, 7.5f)
                horizontalLineTo(12.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0.13f, 2.5f)
                horizontalLineToRelative(22.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.13f, -2.5f)
                close()
                moveTo(40f, 29f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(4f, 10.5f)
                curveToRelative(0f, 3.5f, -3.15f, 6.5f, -9f, 6.5f)
                reflectiveCurveToRelative(-9f, -3f, -9f, -6.5f)
                verticalLineTo(39f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _LinkPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _LinkPerson48: ImageVector? = null
