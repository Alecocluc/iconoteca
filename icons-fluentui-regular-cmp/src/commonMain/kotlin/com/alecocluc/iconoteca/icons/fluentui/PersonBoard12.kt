package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoard12: ImageVector
    get() {
        if (_PersonBoard12 != null) {
            return _PersonBoard12!!
        }
        _PersonBoard12 = ImageVector.Builder(
            name = "PersonBoard12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                close()
                moveTo(2f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                close()
                moveToRelative(1.27f, 7f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(3.27f)
                close()
                moveTo(6f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(1f, 2.25f)
                curveToRelative(0f, 0.75f, -0.5f, 1.5f, -2f, 1.5f)
                reflectiveCurveToRelative(-2f, -0.75f, -2f, -1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _PersonBoard12!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard12: ImageVector? = null
