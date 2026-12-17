package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableBottomRow48: ImageVector
    get() {
        if (_TableBottomRow48 != null) {
            return _TableBottomRow48!!
        }
        _TableBottomRow48 = ImageVector.Builder(
            name = "TableBottomRow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42f, 12.25f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineTo(29f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(29f)
                horizontalLineTo(42f)
                verticalLineTo(12.25f)
                close()
                moveTo(8.5f, 40.75f)
                arcToRelative(6.24f, 6.24f, 0f, false, true, -2.5f, -5f)
                verticalLineTo(31.5f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(42f)
                horizontalLineToRelative(-4.25f)
                curveToRelative(-1.4f, 0f, -2.7f, -0.46f, -3.75f, -1.25f)
                close()
                moveTo(42f, 31.5f)
                horizontalLineTo(31.5f)
                verticalLineTo(42f)
                horizontalLineToRelative(4.25f)
                arcTo(6.22f, 6.22f, 0f, false, false, 42f, 35.75f)
                verticalLineTo(31.5f)
                close()
                moveTo(29f, 42f)
                horizontalLineTo(19f)
                verticalLineTo(31.5f)
                horizontalLineToRelative(10f)
                verticalLineTo(42f)
                close()
            }
        }.build()
        return _TableBottomRow48!!
    }

@Suppress("ObjectPropertyName")
private var _TableBottomRow48: ImageVector? = null
