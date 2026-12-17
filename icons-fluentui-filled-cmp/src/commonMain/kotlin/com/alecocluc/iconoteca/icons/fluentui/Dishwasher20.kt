package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dishwasher20: ImageVector
    get() {
        if (_Dishwasher20 != null) {
            return _Dishwasher20!!
        }
        _Dishwasher20 = ImageVector.Builder(
            name = "Dishwasher20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8f, 14f)
                horizontalLineTo(6.91f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, -0.91f)
                verticalLineToRelative(-1.43f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2f, -3.16f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.17f, -0.03f, -0.34f, -0.09f, -0.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveTo(6.75f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(10f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(2.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, 2.45f)
                verticalLineTo(17f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, -2.45f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Dishwasher20!!
    }

@Suppress("ObjectPropertyName")
private var _Dishwasher20: ImageVector? = null
