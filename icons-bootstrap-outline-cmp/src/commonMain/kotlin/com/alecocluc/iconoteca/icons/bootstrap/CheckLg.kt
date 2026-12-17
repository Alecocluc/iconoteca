package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.CheckLg: ImageVector
    get() {
        if (_CheckLg != null) {
            return _CheckLg!!
        }
        _CheckLg = ImageVector.Builder(
            name = "CheckLg",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.736f, 3.97f)
                arcToRelative(0.733f, 0.733f, 0f, false, true, 1.047f, 0f)
                curveToRelative(0.286f, 0.289f, 0.29f, 0.756f, 0.01f, 1.05f)
                lineTo(7.88f, 12.01f)
                arcToRelative(0.733f, 0.733f, 0f, false, true, -1.065f, 0.02f)
                lineTo(3.217f, 8.384f)
                arcToRelative(0.757f, 0.757f, 0f, false, true, 0f, -1.06f)
                arcToRelative(0.733f, 0.733f, 0f, false, true, 1.047f, 0f)
                lineToRelative(3.052f, 3.093f)
                lineToRelative(5.4f, -6.425f)
                close()
            }
        }.build()
        return _CheckLg!!
    }

@Suppress("ObjectPropertyName")
private var _CheckLg: ImageVector? = null
