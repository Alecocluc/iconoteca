package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Backpack28: ImageVector
    get() {
        if (_Backpack28 != null) {
            return _Backpack28!!
        }
        _Backpack28 = ImageVector.Builder(
            name = "Backpack28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 12.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                close()
                moveTo(14f, 2f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -5.19f, 4.45f)
                arcTo(10f, 10f, 0f, false, false, 4f, 15f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-1f)
                arcToRelative(10f, 10f, 0f, false, false, -4.81f, -8.55f)
                arcTo(5.25f, 5.25f, 0f, false, false, 14f, 2f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(-0.91f, 0f, -1.8f, 0.12f, -2.64f, 0.35f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.28f, 0f)
                curveTo(15.8f, 5.12f, 14.9f, 5f, 14f, 5f)
                close()
                moveToRelative(-1.75f, 4f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6.5f)
                curveTo(9.78f, 14f, 9f, 13.22f, 9f, 12.25f)
                curveTo(9f, 10.45f, 10.46f, 9f, 12.25f, 9f)
                close()
                moveTo(9f, 19.25f)
                verticalLineTo(17.5f)
                horizontalLineTo(4f)
                verticalLineTo(22f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
            }
        }.build()
        return _Backpack28!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack28: ImageVector? = null
