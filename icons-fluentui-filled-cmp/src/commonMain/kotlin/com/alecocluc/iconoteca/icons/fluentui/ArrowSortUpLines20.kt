package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortUpLines20: ImageVector
    get() {
        if (_ArrowSortUpLines20 != null) {
            return _ArrowSortUpLines20!!
        }
        _ArrowSortUpLines20 = ImageVector.Builder(
            name = "ArrowSortUpLines20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 17.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.68f)
                lineToRelative(-1.45f, 1.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, -1.02f)
                lineToRelative(2.75f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, 0f)
                lineToRelative(2.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, 1.02f)
                lineTo(15f, 4.68f)
                verticalLineToRelative(12.57f)
                close()
                moveTo(2.75f, 16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(5f, 12.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(3.75f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _ArrowSortUpLines20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUpLines20: ImageVector? = null
