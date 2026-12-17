package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FiberManualRecord: ImageVector
    get() {
        if (_FiberManualRecord != null) {
            return _FiberManualRecord!!
        }
        _FiberManualRecord = ImageVector.Builder(
            name = "FiberManualRecord",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                close()
            }
        }.build()
        return _FiberManualRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberManualRecord: ImageVector? = null
