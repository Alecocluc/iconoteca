package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitHeight20: ImageVector
    get() {
        if (_ArrowAutofitHeight20 != null) {
            return _ArrowAutofitHeight20!!
        }
        _ArrowAutofitHeight20 = ImageVector.Builder(
            name = "ArrowAutofitHeight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 3.63f)
                lineToRelative(1.14f, 1.18f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.72f, -0.7f)
                lineToRelative(-1.82f, -1.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 0f)
                lineTo(12.14f, 4.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.72f, 0.7f)
                lineTo(14f, 3.63f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.63f)
                close()
                moveTo(3f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(13.14f, 10.2f)
                lineTo(15f, 16.36f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(3.87f)
                lineToRelative(-1.14f, -1.18f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, 0.7f)
                lineToRelative(1.82f, 1.88f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.3f, 1.08f, 0f)
                lineToRelative(1.82f, -1.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, -0.7f)
                close()
            }
        }.build()
        return _ArrowAutofitHeight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitHeight20: ImageVector? = null
