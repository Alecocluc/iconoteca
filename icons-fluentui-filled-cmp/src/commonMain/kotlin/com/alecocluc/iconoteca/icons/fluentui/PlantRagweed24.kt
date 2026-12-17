package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlantRagweed24: ImageVector
    get() {
        if (_PlantRagweed24 != null) {
            return _PlantRagweed24!!
        }
        _PlantRagweed24 = ImageVector.Builder(
            name = "PlantRagweed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -2.95f, 3.54f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.7f, 9.75f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 14f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(4.69f)
                lineToRelative(-3.47f, -3.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(4.53f, 4.53f)
                verticalLineToRelative(1.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.44f)
                lineToRelative(4.53f, -4.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3.47f, 3.47f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.79f, -4.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.34f, -4.2f)
                arcTo(3.01f, 3.01f, 0f, false, false, 12f, 2f)
                close()
            }
        }.build()
        return _PlantRagweed24!!
    }

@Suppress("ObjectPropertyName")
private var _PlantRagweed24: ImageVector? = null
