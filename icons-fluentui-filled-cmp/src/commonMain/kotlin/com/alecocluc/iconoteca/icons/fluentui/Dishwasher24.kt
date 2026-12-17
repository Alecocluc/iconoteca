package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dishwasher24: ImageVector
    get() {
        if (_Dishwasher24 != null) {
            return _Dishwasher24!!
        }
        _Dishwasher24 = ImageVector.Builder(
            name = "Dishwasher24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(5.99f, 4.26f)
                lineToRelative(-0.02f, -0.01f)
                horizontalLineTo(21f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(8.48f)
                arcTo(1.75f, 1.75f, 0f, false, false, 7f, 19.52f)
                verticalLineToRelative(-1.9f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 2.5f, -3.87f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.46f, -0.18f, -0.9f, -0.51f, -1.24f)
                close()
                moveTo(9f, 6.25f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(3.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-10f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.5f, 3.16f)
                verticalLineToRelative(3.59f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3.59f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.5f, -3.16f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Dishwasher24!!
    }

@Suppress("ObjectPropertyName")
private var _Dishwasher24: ImageVector? = null
