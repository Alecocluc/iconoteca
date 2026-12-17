package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FixedWidth24: ImageVector
    get() {
        if (_FixedWidth24 != null) {
            return _FixedWidth24!!
        }
        _FixedWidth24 = ImageVector.Builder(
            name = "FixedWidth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 4.69f)
                curveToRelative(0f, -0.38f, -0.34f, -0.69f, -0.75f, -0.69f)
                reflectiveCurveTo(3f, 4.3f, 3f, 4.69f)
                verticalLineTo(8.8f)
                curveToRelative(0f, 0.38f, 0.34f, 0.69f, 0.75f, 0.69f)
                reflectiveCurveToRelative(0.75f, -0.3f, 0.75f, -0.69f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(6.75f)
                verticalLineToRelative(1.31f)
                curveToRelative(0f, 0.38f, 0.34f, 0.69f, 0.75f, 0.69f)
                reflectiveCurveToRelative(0.75f, -0.3f, 0.75f, -0.69f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(6.75f)
                verticalLineToRelative(1.31f)
                curveToRelative(0f, 0.38f, 0.34f, 0.69f, 0.75f, 0.69f)
                reflectiveCurveToRelative(0.75f, -0.3f, 0.75f, -0.69f)
                verticalLineTo(4.7f)
                curveToRelative(0f, -0.38f, -0.34f, -0.69f, -0.75f, -0.69f)
                reflectiveCurveToRelative(-0.75f, 0.3f, -0.75f, 0.69f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6.75f)
                verticalLineTo(4.69f)
                curveToRelative(0f, -0.38f, -0.34f, -0.69f, -0.75f, -0.69f)
                reflectiveCurveToRelative(-0.75f, 0.3f, -0.75f, 0.69f)
                verticalLineTo(6f)
                horizontalLineTo(4.5f)
                verticalLineTo(4.69f)
                close()
                moveTo(5.75f, 11f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 13.75f)
                verticalLineToRelative(4f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 17.75f)
                verticalLineToRelative(-4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 11f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(5.5f, 1.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(1.5f, 6.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _FixedWidth24!!
    }

@Suppress("ObjectPropertyName")
private var _FixedWidth24: ImageVector? = null
