package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRightDashes12: ImageVector
    get() {
        if (_ArrowUpRightDashes12 != null) {
            return _ArrowUpRightDashes12!!
        }
        _ArrowUpRightDashes12 = ImageVector.Builder(
            name = "ArrowUpRightDashes12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.69f)
                lineTo(6.97f, 3.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(9.5f, 3.56f)
                verticalLineToRelative(3.69f)
                close()
                moveToRelative(-3.22f, -0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(3.97f, 6.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(1.25f, -1.25f)
                close()
                moveToRelative(-3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(0.97f, 9.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.25f, -1.25f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes12: ImageVector? = null
