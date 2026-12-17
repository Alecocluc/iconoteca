package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkPerson24: ImageVector
    get() {
        if (_LinkPerson24 != null) {
            return _LinkPerson24!!
        }
        _LinkPerson24 = ImageVector.Builder(
            name = "LinkPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.78f)
                arcTo(5f, 5f, 0f, false, false, 7f, 15f)
                horizontalLineToRelative(2.12f)
                arcTo(1f, 1f, 0f, false, false, 9f, 13f)
                horizontalLineTo(6.82f)
                arcTo(3f, 3f, 0f, false, true, 7f, 7f)
                horizontalLineToRelative(2.12f)
                arcTo(1f, 1f, 0f, false, false, 10f, 6f)
                close()
                moveToRelative(12f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-2.12f)
                arcTo(1f, 1f, 0f, false, false, 15f, 7f)
                horizontalLineToRelative(2.18f)
                arcToRelative(3f, 3f, 0f, false, true, 2.33f, 4.64f)
                curveToRelative(0.58f, 0.4f, 1.02f, 0.97f, 1.27f, 1.63f)
                arcTo(4.98f, 4.98f, 0f, false, false, 22f, 10f)
                close()
                moveToRelative(-5f, -1f)
                horizontalLineTo(6.88f)
                arcTo(1f, 1f, 0f, false, false, 7f, 11f)
                horizontalLineToRelative(10.12f)
                arcTo(1f, 1f, 0f, false, false, 17f, 9f)
                close()
                moveToRelative(3f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(13f, 21.44f, 13f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _LinkPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkPerson24: ImageVector? = null
