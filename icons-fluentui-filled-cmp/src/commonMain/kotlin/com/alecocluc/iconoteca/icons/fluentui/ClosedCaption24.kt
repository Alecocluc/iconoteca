package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClosedCaption24: ImageVector
    get() {
        if (_ClosedCaption24 != null) {
            return _ClosedCaption24!!
        }
        _ClosedCaption24 = ImageVector.Builder(
            name = "ClosedCaption24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 4f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(5.25f, 4f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-8.13f, 4.6f)
                curveTo(8.22f, 7.22f, 5.5f, 8.85f, 5.5f, 12f)
                curveToRelative(0f, 3.14f, 2.72f, 4.77f, 5.12f, 3.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -1.3f)
                curveTo(8.48f, 14.9f, 7f, 14f, 7f, 12f)
                reflectiveCurveToRelative(1.48f, -2.9f, 2.88f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.74f, -1.3f)
                close()
                moveToRelative(7.5f, 0f)
                curveTo(15.72f, 7.22f, 13f, 8.85f, 13f, 12f)
                curveToRelative(0f, 3.14f, 2.72f, 4.77f, 5.12f, 3.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -1.3f)
                curveToRelative(-1.4f, 0.8f, -2.88f, -0.1f, -2.88f, -2.1f)
                reflectiveCurveToRelative(1.48f, -2.9f, 2.88f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.74f, -1.3f)
                close()
            }
        }.build()
        return _ClosedCaption24!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaption24: ImageVector? = null
