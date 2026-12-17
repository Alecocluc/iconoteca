package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.OfflineShare: ImageVector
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
                verticalLineToRelative(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(12f)
                verticalLineTo(1f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineToRelative(-8f)
                verticalLineTo(5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 10.25f)
                horizontalLineToRelative(2f)
                verticalLineTo(12f)
                lineTo(17f, 9.5f)
                lineTo(14.5f, 7f)
                verticalLineToRelative(1.75f)
                horizontalLineTo(11f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _OfflineShare!!
    }

@Suppress("ObjectPropertyName")
private var _OfflineShare: ImageVector? = null
