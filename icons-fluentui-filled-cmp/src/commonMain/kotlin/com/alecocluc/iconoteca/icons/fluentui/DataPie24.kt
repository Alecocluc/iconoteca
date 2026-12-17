package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataPie24: ImageVector
    get() {
        if (_DataPie24 != null) {
            return _DataPie24!!
        }
        _DataPie24 = ImageVector.Builder(
            name = "DataPie24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.27f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.77f, 0.75f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, -0.77f)
                arcTo(9f, 9f, 0f, false, false, 13.27f, 2f)
                close()
                moveToRelative(-2.51f, 2.21f)
                curveToRelative(0.15f, 0.14f, 0.24f, 0.34f, 0.24f, 0.55f)
                verticalLineToRelative(5.99f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(5.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.82f)
                arcToRelative(9f, 9f, 0f, true, true, -9.78f, -9.8f)
                curveToRelative(0.21f, -0.02f, 0.42f, 0.05f, 0.58f, 0.2f)
                close()
            }
        }.build()
        return _DataPie24!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie24: ImageVector? = null
