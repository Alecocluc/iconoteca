package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddCircle12: ImageVector
    get() {
        if (_AddCircle12 != null) {
            return _AddCircle12!!
        }
        _AddCircle12 = ImageVector.Builder(
            name = "AddCircle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3.5f)
                curveToRelative(0.23f, 0f, 0.42f, 0.19f, 0.42f, 0.42f)
                verticalLineToRelative(1.66f)
                horizontalLineToRelative(1.66f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, 0.84f)
                horizontalLineTo(6.42f)
                verticalLineToRelative(1.66f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.84f, 0f)
                verticalLineTo(6.42f)
                horizontalLineTo(3.92f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, -0.84f)
                horizontalLineToRelative(1.66f)
                verticalLineTo(3.92f)
                curveToRelative(0f, -0.23f, 0.19f, -0.42f, 0.42f, -0.42f)
                close()
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 1f, 6f)
                close()
                moveToRelative(5f, -4.17f)
                arcToRelative(4.17f, 4.17f, 0f, true, false, 0f, 8.34f)
                arcToRelative(4.17f, 4.17f, 0f, false, false, 0f, -8.34f)
                close()
            }
        }.build()
        return _AddCircle12!!
    }

@Suppress("ObjectPropertyName")
private var _AddCircle12: ImageVector? = null
