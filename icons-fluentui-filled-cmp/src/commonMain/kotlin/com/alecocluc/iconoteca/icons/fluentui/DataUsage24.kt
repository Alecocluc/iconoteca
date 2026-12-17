package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataUsage24: ImageVector
    get() {
        if (_DataUsage24 != null) {
            return _DataUsage24!!
        }
        _DataUsage24 = ImageVector.Builder(
            name = "DataUsage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(7.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.75f, 9f)
                close()
                moveToRelative(8.5f, -2f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -0.75f, 0.73f)
                verticalLineToRelative(8.54f)
                curveToRelative(0f, 0.4f, 0.34f, 0.73f, 0.75f, 0.73f)
                reflectiveCurveToRelative(0.75f, -0.33f, 0.75f, -0.73f)
                verticalLineTo(7.73f)
                curveToRelative(0f, -0.4f, -0.34f, -0.73f, -0.75f, -0.73f)
                close()
                moveToRelative(-4.27f, 5f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.73f)
                lineToRelative(0.04f, 3.55f)
                curveToRelative(0f, 0.4f, 0.33f, 0.72f, 0.73f, 0.72f)
                curveToRelative(0.4f, 0f, 0.73f, -0.34f, 0.73f, -0.74f)
                lineToRelative(-0.04f, -3.54f)
                curveToRelative(0f, -0.4f, -0.33f, -0.73f, -0.73f, -0.72f)
                close()
            }
        }.build()
        return _DataUsage24!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsage24: ImageVector? = null
