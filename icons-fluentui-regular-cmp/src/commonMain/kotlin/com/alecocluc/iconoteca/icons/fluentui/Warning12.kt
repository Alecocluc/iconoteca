package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Warning12: ImageVector
    get() {
        if (_Warning12 != null) {
            return _Warning12!!
        }
        _Warning12 = ImageVector.Builder(
            name = "Warning12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.28f, 1.97f)
                arcToRelative(2f, 2f, 0f, false, true, 3.43f, 0f)
                lineToRelative(3f, 5f)
                arcTo(2f, 2f, 0f, false, true, 9f, 10f)
                horizontalLineTo(3f)
                arcTo(2f, 2f, 0f, false, true, 1.3f, 6.98f)
                lineToRelative(3f, -5f)
                close()
                moveToRelative(2.58f, 0.52f)
                arcToRelative(1f, 1f, 0f, false, false, -1.72f, 0f)
                lineToRelative(-3f, 5f)
                arcTo(1f, 1f, 0f, false, false, 3f, 9f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.85f, -1.5f)
                lineToRelative(-3f, -5.01f)
                close()
                moveTo(6f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(6f, 3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Warning12!!
    }

@Suppress("ObjectPropertyName")
private var _Warning12: ImageVector? = null
