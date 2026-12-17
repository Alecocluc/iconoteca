package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddSubtractCircle24: ImageVector
    get() {
        if (_AddSubtractCircle24 != null) {
            return _AddSubtractCircle24!!
        }
        _AddSubtractCircle24 = ImageVector.Builder(
            name = "AddSubtractCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 15.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(-3.5f, -8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(6.75f)
                close()
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 20f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 6.52f, -13.96f)
                lineTo(6.54f, 18.52f)
                arcTo(8.47f, 8.47f, 0f, false, false, 12f, 20.5f)
                close()
                moveToRelative(-6.52f, -3.04f)
                lineTo(17.46f, 5.48f)
                arcTo(8.5f, 8.5f, 0f, false, false, 5.49f, 17.45f)
                close()
            }
        }.build()
        return _AddSubtractCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle24: ImageVector? = null
