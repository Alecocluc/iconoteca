package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pill24: ImageVector
    get() {
        if (_Pill24 != null) {
            return _Pill24!!
        }
        _Pill24 = ImageVector.Builder(
            name = "Pill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.53f, 15.47f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.84f, 0.84f, -2.2f, 0.85f, -3.05f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 17.26f)
                curveToRelative(0.2f, 0f, 0.4f, 0.08f, 0.53f, 0.22f)
                curveToRelative(0.26f, 0.26f, 0.68f, 0.26f, 0.94f, 0f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(13.3f, 3.53f)
                arcToRelative(5.07f, 5.07f, 0f, true, true, 7.17f, 7.17f)
                lineToRelative(-9.77f, 9.77f)
                arcToRelative(5.07f, 5.07f, 0f, false, true, -7.18f, -7.17f)
                lineToRelative(9.78f, -9.77f)
                close()
                moveToRelative(6.11f, 1.06f)
                arcToRelative(3.57f, 3.57f, 0f, false, false, -5.05f, 0f)
                lineTo(10f, 8.94f)
                lineTo(15.05f, 14f)
                lineToRelative(4.36f, -4.35f)
                arcToRelative(3.57f, 3.57f, 0f, false, false, 0f, -5.05f)
                close()
                moveTo(14f, 15.06f)
                lineTo(8.94f, 10f)
                lineTo(4.6f, 14.36f)
                arcToRelative(3.57f, 3.57f, 0f, true, false, 5.05f, 5.05f)
                lineToRelative(4.35f, -4.35f)
                close()
            }
        }.build()
        return _Pill24!!
    }

@Suppress("ObjectPropertyName")
private var _Pill24: ImageVector? = null
