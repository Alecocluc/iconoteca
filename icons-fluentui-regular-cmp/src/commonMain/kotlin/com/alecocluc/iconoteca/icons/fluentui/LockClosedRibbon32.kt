package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedRibbon32: ImageVector
    get() {
        if (_LockClosedRibbon32 != null) {
            return _LockClosedRibbon32!!
        }
        _LockClosedRibbon32 = ImageVector.Builder(
            name = "LockClosedRibbon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 30f)
                arcToRelative(1f, 1f, 0f, false, true, -1.53f, 0.85f)
                lineTo(24.5f, 29f)
                lineToRelative(-2.97f, 1.85f)
                arcTo(1f, 1f, 0f, false, true, 20f, 30f)
                verticalLineToRelative(-4.14f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 9f, 0f)
                verticalLineTo(30f)
                close()
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(3.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.57f, 2.55f)
                arcToRelative(7.05f, 7.05f, 0f, false, false, -2.42f, 0.05f)
                arcTo(2.49f, 2.49f, 0f, false, false, 21.5f, 13f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 15.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 24.5f)
                verticalLineToRelative(-9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4f, -4.47f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
                moveToRelative(8.5f, 13f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(16f, 18.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
                moveTo(16f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
        }.build()
        return _LockClosedRibbon32!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedRibbon32: ImageVector? = null
