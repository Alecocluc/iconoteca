package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.OfflineShare: ImageVector
    get() {
        if (_OfflineShare != null) {
            return _OfflineShare!!
        }
        _OfflineShare = ImageVector.Builder(
            name = "OfflineShare",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 1f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(-8f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(0f, -10f)
                horizontalLineToRelative(-8f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 10.25f)
                horizontalLineToRelative(1.63f)
                lineToRelative(-0.69f, 0.69f)
                lineTo(14.5f, 12f)
                lineTo(17f, 9.5f)
                lineTo(14.5f, 7f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(0.69f, 0.69f)
                horizontalLineTo(12f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.75f)
                close()
            }
        }.build()
        return _OfflineShare!!
    }

@Suppress("ObjectPropertyName")
private var _OfflineShare: ImageVector? = null
