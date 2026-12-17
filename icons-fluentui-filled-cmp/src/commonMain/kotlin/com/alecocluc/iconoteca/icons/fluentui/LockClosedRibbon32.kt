package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LockClosedRibbon32: ImageVector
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
                arcToRelative(7f, 7f, 0f, false, false, -7.97f, 5.72f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -0.09f, 1.58f)
                curveToRelative(0.06f, 1.17f, 0.42f, 2.28f, 0.99f, 3.23f)
                verticalLineTo(29f)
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
