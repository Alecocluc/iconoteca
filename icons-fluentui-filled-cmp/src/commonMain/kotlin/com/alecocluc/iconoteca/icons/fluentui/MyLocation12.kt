package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MyLocation12: ImageVector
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
                    moveTo(6f, 7.75f)
                    arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                    arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                    close()
                    moveToRelative(0.75f, -5.68f)
                    arcToRelative(4f, 4f, 0f, false, true, 3.18f, 3.18f)
                    horizontalLineToRelative(1.32f)
                    arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                    horizontalLineTo(9.93f)
                    arcToRelative(4f, 4f, 0f, false, true, -3.18f, 3.18f)
                    verticalLineToRelative(1.32f)
                    arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                    verticalLineTo(9.93f)
                    arcToRelative(4f, 4f, 0f, false, true, -3.18f, -3.18f)
                    horizontalLineTo(0.75f)
                    arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                    horizontalLineToRelative(1.32f)
                    arcToRelative(4f, 4f, 0f, false, true, 3.18f, -3.18f)
                    verticalLineTo(0.75f)
                    arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                    verticalLineToRelative(1.32f)
                    close()
                    moveTo(8.5f, 6f)
                    arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                    arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                    close()
                }
            }
        }.build()
        return _MyLocation12!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation12: ImageVector? = null
