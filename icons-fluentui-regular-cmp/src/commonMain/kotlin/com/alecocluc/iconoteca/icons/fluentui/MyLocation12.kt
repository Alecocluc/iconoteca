package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MyLocation12: ImageVector
    get() {
        if (_MyLocation12 != null) {
            return _MyLocation12!!
        }
        _MyLocation12 = ImageVector.Builder(
            name = "MyLocation12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            group(
                clipPathData = PathData {
                    moveTo(0f, 0f)
                    horizontalLineToRelative(12f)
                    verticalLineToRelative(12f)
                    horizontalLineTo(0f)
                    close()
                },
            ) {
                path(
                    fill = SolidColor(Color(0xFF000000)),
                ) {
                    moveTo(6f, 8f)
                    arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                    arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                    close()
                    moveToRelative(-0.5f, -5.97f)
                    verticalLineTo(0.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                    verticalLineToRelative(1.53f)
                    arcTo(4f, 4f, 0f, false, true, 9.97f, 5.5f)
                    horizontalLineToRelative(1.53f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                    horizontalLineTo(9.97f)
                    arcTo(4f, 4f, 0f, false, true, 6.5f, 9.97f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.03f)
                    verticalLineToRelative(1.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                    verticalLineTo(10f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.03f)
                    arcTo(4f, 4f, 0f, false, true, 2.03f, 6.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, 0f)
                    horizontalLineTo(0.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                    horizontalLineTo(2f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 0.03f, 0f)
                    arcTo(4f, 4f, 0f, false, true, 5.5f, 2.03f)
                    close()
                    moveTo(3f, 6f)
                    arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                    arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
                    close()
                }
            }
        }.build()
        return _MyLocation12!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation12: ImageVector? = null
