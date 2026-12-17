package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableBottomRow20: ImageVector
    get() {
        if (_TableBottomRow20 != null) {
            return _TableBottomRow20!!
        }
        _TableBottomRow20 = ImageVector.Builder(
            name = "TableBottomRow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineTo(12f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(17f, 14.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-13f, 2f)
                curveToRelative(0.42f, 0.31f, 0.94f, 0.5f, 1.5f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.82f, 0.4f, 1.54f, 1f, 2f)
                close()
                moveTo(8f, 13f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _TableBottomRow20!!
    }

@Suppress("ObjectPropertyName")
private var _TableBottomRow20: ImageVector? = null
