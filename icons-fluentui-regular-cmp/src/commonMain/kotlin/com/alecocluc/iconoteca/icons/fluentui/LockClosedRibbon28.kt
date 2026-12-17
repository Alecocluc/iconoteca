package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedRibbon28: ImageVector
    get() {
        if (_LockClosedRibbon28 != null) {
            return _LockClosedRibbon28!!
        }
        _LockClosedRibbon28 = ImageVector.Builder(
            name = "LockClosedRibbon28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 26.3f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -1.13f, 0.55f)
                lineTo(21.5f, 25f)
                lineToRelative(-2.37f, 1.86f)
                arcTo(0.7f, 0.7f, 0f, false, true, 18f, 26.3f)
                verticalLineToRelative(-3.56f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 7f, 0f)
                verticalLineToRelative(3.56f)
                close()
                moveTo(14f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5.5f, 5.5f)
                verticalLineTo(10f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.46f, 3.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.46f, -0.2f)
                horizontalLineToRelative(-0.13f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.12f, -1.5f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(17f)
                verticalLineTo(26f)
                horizontalLineTo(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 22.25f)
                verticalLineToRelative(-8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.5f, -3.74f)
                verticalLineTo(7.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 14f, 2f)
                close()
                moveToRelative(7.5f, 12f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -3.5f, 7.33f)
                verticalLineToRelative(-0.01f)
                arcTo(4.5f, 4.5f, 0f, false, true, 21.5f, 14f)
                close()
                moveTo(14f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(0f, -13f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(10f)
                horizontalLineToRelative(8f)
                verticalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
        }.build()
        return _LockClosedRibbon28!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedRibbon28: ImageVector? = null
