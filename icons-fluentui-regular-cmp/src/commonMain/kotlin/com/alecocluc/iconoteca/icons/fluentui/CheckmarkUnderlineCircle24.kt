package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkUnderlineCircle24: ImageVector
    get() {
        if (_CheckmarkUnderlineCircle24 != null) {
            return _CheckmarkUnderlineCircle24!!
        }
        _CheckmarkUnderlineCircle24 = ImageVector.Builder(
            name = "CheckmarkUnderlineCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.75f, 11.44f)
                lineToRelative(4.47f, -4.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-2.5f, -2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8.7f, 9.4f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(1.97f, 1.97f)
                close()
                moveTo(8.5f, 15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(10f, -8.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
            }
        }.build()
        return _CheckmarkUnderlineCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkUnderlineCircle24: ImageVector? = null
