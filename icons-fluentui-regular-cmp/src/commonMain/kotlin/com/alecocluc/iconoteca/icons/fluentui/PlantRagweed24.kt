package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlantRagweed24: ImageVector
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
                moveTo(9f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, 5.95f, 0.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.34f, 4.21f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14.5f, 14f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(4.69f)
                lineToRelative(3.47f, -3.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-4.53f, 4.53f)
                verticalLineToRelative(1.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.44f)
                lineToRelative(-4.53f, -4.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(3.47f, 3.47f)
                verticalLineTo(14f)
                horizontalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.79f, -4.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.34f, -4.2f)
                arcTo(3.01f, 3.01f, 0f, false, true, 9f, 5f)
                close()
                moveToRelative(0.5f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.62f, -1.17f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 10.13f, 7f)
                horizontalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PlantRagweed24!!
    }

@Suppress("ObjectPropertyName")
private var _PlantRagweed24: ImageVector? = null
