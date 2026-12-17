package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FilterDismiss16: ImageVector
    get() {
        if (_FilterDismiss16 != null) {
            return _FilterDismiss16!!
        }
        _FilterDismiss16 = ImageVector.Builder(
            name = "FilterDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.26f, 9f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, 1.95f, 1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.76f)
                close()
                moveTo(5.02f, 5f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0.07f, 1.5f)
                horizontalLineTo(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.52f)
                close()
                moveToRelative(0.48f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(5f, -3f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(1.85f, -6.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(11.21f, 5.5f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10.5f, 6.21f)
                lineTo(9.35f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(9.79f, 5.5f)
                lineTo(8.65f, 4.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _FilterDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _FilterDismiss16: ImageVector? = null
