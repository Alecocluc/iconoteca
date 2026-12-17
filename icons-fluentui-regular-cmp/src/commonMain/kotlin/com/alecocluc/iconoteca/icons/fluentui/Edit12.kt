package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Edit12: ImageVector
    get() {
        if (_Edit12 != null) {
            return _Edit12!!
        }
        _Edit12 = ImageVector.Builder(
            name = "Edit12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.44f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-0.55f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.08f, 0.08f)
                lineTo(1.65f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.25f)
                lineToRelative(-0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.59f, 0.59f)
                lineToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.26f, -0.14f)
                lineToRelative(6.08f, -6.08f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.7f)
                close()
                moveTo(7.5f, 3.21f)
                lineToRelative(1.3f, 1.3f)
                lineToRelative(-5.04f, 5.03f)
                lineToRelative(-1.62f, 0.32f)
                lineToRelative(0.32f, -1.61f)
                lineTo(7.5f, 3.2f)
                close()
                moveToRelative(2f, 0.58f)
                lineTo(8.2f, 2.5f)
                lineToRelative(0.24f, -0.23f)
                arcToRelative(0.91f, 0.91f, 0f, true, true, 1.3f, 1.3f)
                lineToRelative(-0.24f, 0.22f)
                close()
            }
        }.build()
        return _Edit12!!
    }

@Suppress("ObjectPropertyName")
private var _Edit12: ImageVector? = null
