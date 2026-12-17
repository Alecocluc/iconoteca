package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Location12: ImageVector
    get() {
        if (_Location12 != null) {
            return _Location12!!
        }
        _Location12 = ImageVector.Builder(
            name = "Location12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 0.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 5f)
                curveToRelative(0f, 1.86f, -1.42f, 3.81f, -4.2f, 5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0f)
                curveTo(2.92f, 8.81f, 1.5f, 6.86f, 1.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 0.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2.5f, 5f)
                curveToRelative(0f, 1.36f, 1.06f, 2.92f, 3.22f, 4.65f)
                lineToRelative(0.28f, 0.22f)
                lineToRelative(0.28f, -0.22f)
                curveTo(8.44f, 7.92f, 9.5f, 6.35f, 9.5f, 5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 1.5f)
                close()
                moveTo(6f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _Location12!!
    }

@Suppress("ObjectPropertyName")
private var _Location12: ImageVector? = null
