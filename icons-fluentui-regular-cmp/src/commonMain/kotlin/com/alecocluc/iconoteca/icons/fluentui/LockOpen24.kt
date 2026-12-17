package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockOpen24: ImageVector
    get() {
        if (_LockOpen24 != null) {
            return _LockOpen24!!
        }
        _LockOpen24 = ImageVector.Builder(
            name = "LockOpen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 1f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, 4.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -6.5f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.25f)
                curveTo(18.55f, 8f, 20f, 9.46f, 20f, 11.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-7.5f)
                curveTo(4f, 9.45f, 5.46f, 8f, 7.25f, 8f)
                horizontalLineTo(14f)
                verticalLineTo(5.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 18.75f, 1f)
                close()
                moveTo(7.25f, 9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(12f, 13.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _LockOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpen24: ImageVector? = null
