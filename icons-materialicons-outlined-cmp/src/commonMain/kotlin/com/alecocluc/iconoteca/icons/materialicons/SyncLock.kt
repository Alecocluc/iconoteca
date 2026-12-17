package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SyncLock: ImageVector
    get() {
        if (_SyncLock != null) {
            return _SyncLock!!
        }
        _SyncLock = ImageVector.Builder(
            name = "SyncLock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4.26f)
                verticalLineToRelative(2.09f)
                curveTo(7.67f, 7.18f, 6f, 9.39f, 6f, 12f)
                curveToRelative(0f, 1.77f, 0.78f, 3.34f, 2f, 4.44f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.73f)
                arcTo(7.942f, 7.942f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -3.73f, 2.55f, -6.85f, 6f, -7.74f)
                close()
                moveTo(20f, 4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.56f)
                curveToRelative(1.22f, 1.1f, 2f, 2.67f, 2f, 4.44f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -2.4f, -1.06f, -4.54f, -2.73f, -6f)
                horizontalLineTo(20f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 13f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _SyncLock!!
    }

@Suppress("ObjectPropertyName")
private var _SyncLock: ImageVector? = null
