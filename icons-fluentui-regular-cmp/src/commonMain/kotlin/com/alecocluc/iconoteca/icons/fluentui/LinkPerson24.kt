package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkPerson24: ImageVector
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
                moveTo(10f, 5.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.25f, 5f)
                horizontalLineToRelative(-2.5f)
                arcTo(5f, 5f, 0f, false, false, 7f, 15f)
                horizontalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.11f, -1.5f)
                horizontalLineTo(6.8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0.2f, -7f)
                horizontalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.64f, -0.75f)
                close()
                moveTo(22f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.11f, 1.5f)
                horizontalLineToRelative(2.45f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.7f, 5.46f)
                curveToRelative(0.39f, 0.36f, 0.69f, 0.8f, 0.88f, 1.31f)
                arcTo(4.98f, 4.98f, 0f, false, false, 22f, 10f)
                close()
                moveToRelative(-5f, -0.75f)
                horizontalLineTo(6.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(3f, 5.25f)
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
